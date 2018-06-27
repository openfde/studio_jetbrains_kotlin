/*
 * Copyright 2010-2017 JetBrains s.r.o.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package org.jetbrains.kotlin.idea.core.script

import com.intellij.openapi.application.Application
import com.intellij.openapi.application.ApplicationManager
import com.intellij.openapi.editor.EditorFactory
import com.intellij.openapi.editor.event.DocumentEvent
import com.intellij.openapi.editor.event.DocumentListener
import com.intellij.openapi.fileEditor.FileDocumentManager
import com.intellij.openapi.fileEditor.FileEditorManager
import com.intellij.openapi.fileEditor.FileEditorManagerListener
import com.intellij.openapi.project.Project
import com.intellij.openapi.util.Key
import com.intellij.openapi.vfs.VirtualFile
import com.intellij.psi.PsiManager
import com.intellij.util.Alarm
import org.jetbrains.annotations.TestOnly
<<<<<<< HEAD   (757f76 Merge 1.2.41 into studio-master-dev)
import org.jetbrains.kotlin.extensions.ProjectExtensionDescriptor
import org.jetbrains.kotlin.idea.core.util.EDT
import org.jetbrains.kotlin.idea.core.util.cancelOnDisposal
import org.jetbrains.kotlin.idea.util.application.runWriteAction
=======
import org.jetbrains.kotlin.idea.KotlinFileType
import org.jetbrains.kotlin.idea.core.script.dependencies.FromFileAttributeScriptDependenciesLoader
import org.jetbrains.kotlin.idea.core.script.dependencies.ScriptDependenciesLoader
import org.jetbrains.kotlin.psi.KtFile
>>>>>>> BRANCH (a41469 Allow plugin installation on Android Studio 3.2 Beta 1)
import org.jetbrains.kotlin.psi.NotNullableUserDataProperty
import org.jetbrains.kotlin.script.ScriptDefinitionProvider
import org.jetbrains.kotlin.script.findScriptDefinition
import kotlin.script.experimental.dependencies.ScriptDependencies
import kotlin.script.experimental.dependencies.ScriptReport

class ScriptDependenciesUpdater(
    private val project: Project,
    private val cache: ScriptDependenciesCache,
    private val scriptDefinitionProvider: ScriptDefinitionProvider
) {
    private val scriptsQueue = Alarm(Alarm.ThreadToUse.SWING_THREAD, project)
    private val scriptChangesListenerDelay = 1400

    init {
        listenForChangesInScripts()
    }

    fun getCurrentDependencies(file: VirtualFile): ScriptDependencies {
        cache[file]?.let { return it }

        val scriptDef = scriptDefinitionProvider.findScriptDefinition(file) ?: return ScriptDependencies.Empty

        FromFileAttributeScriptDependenciesLoader(file, scriptDef, project).updateDependencies()
        ScriptDependenciesLoader.updateDependencies(file, scriptDef, project, shouldNotifyRootsChanged = false)

        return cache[file] ?: ScriptDependencies.Empty
    }

<<<<<<< HEAD   (757f76 Merge 1.2.41 into studio-master-dev)
    fun reloadModifiedScripts() {
        for (it in modifiedScripts.filter { cache[it] != null }) {
            performUpdate(it)
        }
        modifiedScripts.clear()
    }
=======
    private fun listenForChangesInScripts() {
        project.messageBus.connect().subscribe(FileEditorManagerListener.FILE_EDITOR_MANAGER, object : FileEditorManagerListener {
            override fun fileOpened(source: FileEditorManager, file: VirtualFile) {
                if (file.fileType != KotlinFileType.INSTANCE) return
                val scriptDef = scriptDefinitionProvider.findScriptDefinition(file) ?: return
                val ktFile = PsiManager.getInstance(project).findFile(file) as? KtFile ?: return
>>>>>>> BRANCH (a41469 Allow plugin installation on Android Studio 3.2 Beta 1)

                if (!ScriptDefinitionsManager.getInstance(project).isInExpectedLocation(ktFile, scriptDef)) return
                ScriptDependenciesLoader.updateDependencies(file, scriptDef, project, shouldNotifyRootsChanged = true)
            }
        })

<<<<<<< HEAD   (757f76 Merge 1.2.41 into studio-master-dev)
    private fun performUpdate(file: VirtualFile) {
        val scriptDef = scriptDefinitionProvider.findScriptDefinition(file) ?: return
        when (scriptDef.dependencyResolver) {
            is AsyncDependenciesResolver, is LegacyResolverWrapper -> {
                updateAsync(file, scriptDef)
            }
            else -> updateSync(file, scriptDef)
        }
    }
=======
        EditorFactory.getInstance().eventMulticaster.addDocumentListener(object : DocumentListener {
            override fun documentChanged(event: DocumentEvent) {
                if (project.isDisposed) return

                if (ApplicationManager.getApplication().isUnitTestMode && ApplicationManager.getApplication().isScriptDependenciesUpdaterDisabled == true) return
>>>>>>> BRANCH (a41469 Allow plugin installation on Android Studio 3.2 Beta 1)

<<<<<<< HEAD   (757f76 Merge 1.2.41 into studio-master-dev)
    private fun updateAsync(
        file: VirtualFile,
        scriptDefinition: KotlinScriptDefinition
    ) {
        val path = file.path
        val lastRequest = requests[path]

        if (!shouldSendNewRequest(file, lastRequest)) {
            return
        }

        lastRequest?.cancel()

        requests[path] = sendRequest(file, scriptDefinition).stampBy(file)
        return
    }

    private fun shouldSendNewRequest(file: VirtualFile, previousRequest: ModStampedRequest?): Boolean {
        if (previousRequest == null) return true

        return file.modificationStamp != previousRequest.modificationStamp
    }

    private fun sendRequest(
        file: VirtualFile,
        scriptDef: KotlinScriptDefinition
    ): TimeStampedJob {
        val currentTimeStamp = TimeStamps.next()

        val newJob = object : Task.Backgroundable(project, "Kotlin: Loading dependencies for ${file.name} ...", true) {
            override fun run(indicator: ProgressIndicator) {
                if (updateSync(file, scriptDef)) {
                    notifyRootsChanged()
                }
            }
        }
        newJob.queue()
        return TimeStampedJob(newJob, currentTimeStamp)
    }

    private fun launchAsyncUpdate(
        dispatcher: CoroutineDispatcher,
        file: VirtualFile,
        currentTimeStamp: TimeStamp,
        scriptDef: KotlinScriptDefinition,
        doResolve: suspend () -> DependenciesResolver.ResolveResult
    ) = launch(dispatcher + project.cancelOnDisposal) {
        val result = try {
            doResolve()
        } catch (t: Throwable) {
            t.asResolveFailure(scriptDef)
        }

        processResult(file, currentTimeStamp, result, scriptDef)
    }

    private fun processResult(
        file: VirtualFile,
        currentTimeStamp: TimeStamp,
        result: DependenciesResolver.ResolveResult,
        scriptDef: KotlinScriptDefinition
    ) {
        val lastRequest = requests[file.path]
        val lastTimeStamp = lastRequest?.job?.timeStamp
        val isLastSentRequest = lastTimeStamp == null || lastTimeStamp == currentTimeStamp
        if (isLastSentRequest) {
            if (lastRequest != null) {
                // no job running atm unless there is a job started while we process this result
                requests.replace(file.path, lastRequest, ModStampedRequest(lastRequest.modificationStamp, job = null))
            }
            ServiceManager.getService(project, ScriptReportSink::class.java)?.attachReports(file, result.reports)
            val resultingDependencies = result.dependencies?.adjustByDefinition(scriptDef) ?: return
            if (saveNewDependencies(resultingDependencies, file)) {
                notifyRootsChanged()
            }
        }
    }


    fun updateSync(file: VirtualFile, scriptDef: KotlinScriptDefinition): Boolean {
        val result = contentLoader.loadContentsAndResolveDependencies(scriptDef, file)
        if (result.reports.any { it.severity == ScriptReport.Severity.FATAL }) return false

        val newDeps = result.dependencies?.adjustByDefinition(scriptDef) ?: ScriptDependencies.Empty
        return saveNewDependencies(newDeps, file)
    }

    private fun saveNewDependencies(new: ScriptDependencies, file: VirtualFile): Boolean {
        val rootsChanged = cache.hasNotCachedRoots(new)
        if (cache.save(file, new)) {
            file.scriptDependencies = new
        }
        return rootsChanged
    }

    fun notifyRootsChanged() {
        val rootsChangesRunnable = {
            runWriteAction {
                if (project.isDisposed) return@runWriteAction

                ProjectRootManagerEx.getInstanceEx(project)?.makeRootsChange(EmptyRunnable.getInstance(), false, true)
                ScriptDependenciesModificationTracker.getInstance(project).incModificationCount()
            }
        }

        val application = ApplicationManager.getApplication()
        if (application.isUnitTestMode) {
            rootsChangesRunnable()
        } else {
            launch(EDT(project)) {
                rootsChangesRunnable()
            }
        }
    }

    private fun listenToVfsChanges() {
        project.messageBus.connect().subscribe(VirtualFileManager.VFS_CHANGES, object : BulkFileListener.Adapter() {
            val projectFileIndex = ProjectRootManager.getInstance(project).fileIndex
            val application = ApplicationManager.getApplication()

            override fun after(events: List<VFileEvent>) {
                if (application.isUnitTestMode && application.isScriptDependenciesUpdaterDisabled == true) {
=======
                val document = event.document
                val file = FileDocumentManager.getInstance().getFile(document)?.takeIf { it.isInLocalFileSystem } ?: return
                if (!file.isValid) {
                    cache.delete(file)
>>>>>>> BRANCH (a41469 Allow plugin installation on Android Studio 3.2 Beta 1)
                    return
                }

                // only update dependencies for scripts that were touched recently
                if (cache[file] == null) {
                    return
                }

                val scriptDef = scriptDefinitionProvider.findScriptDefinition(file) ?: return
                val ktFile = PsiManager.getInstance(project).findFile(file) as? KtFile ?: return

                if (!ScriptDefinitionsManager.getInstance(project).isInExpectedLocation(ktFile, scriptDef)) return

                scriptsQueue.cancelAllRequests()

                scriptsQueue.addRequest(
                    {
                        FileDocumentManager.getInstance().saveDocument(document)
                        ScriptDependenciesLoader.updateDependencies(file, scriptDef, project, shouldNotifyRootsChanged = true)
                    },
                    scriptChangesListenerDelay,
                    true
                )
            }
        }, project.messageBus.connect())
    }
}

@set: TestOnly
var Application.isScriptDependenciesUpdaterDisabled by NotNullableUserDataProperty(
    Key.create("SCRIPT_DEPENDENCIES_UPDATER_DISABLED"),
    false
)