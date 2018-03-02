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

package org.jetbrains.kotlin.kapt3.stubs

import com.intellij.psi.PsiElement
import com.intellij.psi.PsiFile
import com.sun.tools.javac.parser.Tokens
import com.sun.tools.javac.tree.JCTree
import org.jetbrains.kotlin.kapt3.KaptContext
<<<<<<< HEAD   (f5d847 Kotlin SDK auto-creation is disabled now #KT-23059 Fixed)
=======
import org.jetbrains.kotlin.kapt3.util.isJava9OrLater
>>>>>>> BRANCH (709940 Add changelog for 1.2.21)
import org.jetbrains.org.objectweb.asm.tree.ClassNode
import org.jetbrains.org.objectweb.asm.tree.FieldNode
import org.jetbrains.org.objectweb.asm.tree.MethodNode
import java.io.*

data class KotlinPosition(val path: String, val isRelativePath: Boolean, val pos: Int)

private typealias LineInfoMap = MutableMap<String, KotlinPosition>

class KaptLineMappingCollector(private val kaptContext: KaptContext<*>) {
    companion object {
<<<<<<< HEAD   (f5d847 Kotlin SDK auto-creation is disabled now #KT-23059 Fixed)
        const val KAPT_METADATA_EXTENSION = ".kapt_metadata"
        private const val METADATA_VERSION = 1
=======
        private val METADATA_COMMENT_PREFIX = "@KaptMetadata "
>>>>>>> BRANCH (709940 Add changelog for 1.2.21)

        fun parseFileInfo(file: JCTree.JCCompilationUnit): FileInfo {
<<<<<<< HEAD   (f5d847 Kotlin SDK auto-creation is disabled now #KT-23059 Fixed)
            val sourceUri = file.sourcefile
                ?.toUri()
                ?.takeIf { it.isAbsolute && !it.isOpaque && it.path != null && it.scheme?.toLowerCase() == "file" } ?: return FileInfo.EMPTY
=======
            fun getCommentTree(): Tokens.Comment? {
                if (isJava9OrLater) {
                    val packageElement = JCTree.JCCompilationUnit::class.java.getDeclaredMethod("getPackage").invoke(file) as JCTree?
                    if (packageElement != null) {
                        file.docComments.getComment(packageElement)?.let { return it }
                    }
                }
>>>>>>> BRANCH (709940 Add changelog for 1.2.21)

<<<<<<< HEAD   (f5d847 Kotlin SDK auto-creation is disabled now #KT-23059 Fixed)
            val sourceFile = File(sourceUri).takeIf { it.exists() } ?: return FileInfo.EMPTY
            val kaptMetadataFile = File(sourceFile.parentFile, sourceFile.nameWithoutExtension + KAPT_METADATA_EXTENSION)

            if (!kaptMetadataFile.isFile) {
                return FileInfo.EMPTY
            }

            return deserialize(kaptMetadataFile.readBytes())
=======
                return file.docComments.getComment(file)
            }

            val comment = getCommentTree()?.text?.trim()
                ?.takeIf { it.startsWith(METADATA_COMMENT_PREFIX) }
                ?.drop(METADATA_COMMENT_PREFIX.length)
                    ?: return FileInfo.EMPTY

            return FileInfo.parse(comment)
>>>>>>> BRANCH (709940 Add changelog for 1.2.21)
        }

<<<<<<< HEAD   (f5d847 Kotlin SDK auto-creation is disabled now #KT-23059 Fixed)
        private fun deserialize(data: ByteArray): FileInfo {
=======
        private fun deserializeMetadata(data: String): Pair<LineInfoMap, Map<String, String>> {
>>>>>>> BRANCH (709940 Add changelog for 1.2.21)
            val lineInfo: LineInfoMap = mutableMapOf()
            val signatureInfo = mutableMapOf<String, String>()

<<<<<<< HEAD   (f5d847 Kotlin SDK auto-creation is disabled now #KT-23059 Fixed)
            val ois = ObjectInputStream(ByteArrayInputStream(data))
=======
            val ois = ObjectInputStream(ByteArrayInputStream(Base64.getDecoder().decode(data)))
>>>>>>> BRANCH (709940 Add changelog for 1.2.21)

<<<<<<< HEAD   (f5d847 Kotlin SDK auto-creation is disabled now #KT-23059 Fixed)
            val version = ois.readInt()
            if (version != METADATA_VERSION) {
                return FileInfo.EMPTY
            }

=======
>>>>>>> BRANCH (709940 Add changelog for 1.2.21)
            val lineInfoCount = ois.readInt()
            repeat(lineInfoCount) {
                val fqName = ois.readUTF()
                val path = ois.readUTF()
                val isRelative = ois.readBoolean()
                val pos = ois.readInt()

<<<<<<< HEAD   (f5d847 Kotlin SDK auto-creation is disabled now #KT-23059 Fixed)
                lineInfo[fqName] = KotlinPosition(path, isRelative, pos)
=======
                lineInfo[fqName] = KotlinPosition(path, isRelative, line, column)
>>>>>>> BRANCH (709940 Add changelog for 1.2.21)
            }

            val signatureCount = ois.readInt()
            repeat(signatureCount) {
                val javacSignature = ois.readUTF()
                val methodDesc = ois.readUTF()

                signatureInfo[javacSignature] = methodDesc
            }

<<<<<<< HEAD   (f5d847 Kotlin SDK auto-creation is disabled now #KT-23059 Fixed)
            return FileInfo(lineInfo, signatureInfo)
=======
            return Pair(lineInfo, signatureInfo)
>>>>>>> BRANCH (709940 Add changelog for 1.2.21)
        }

        private fun getJavacSignature(decl: JCTree.JCMethodDecl): String {
            val name = decl.name.toString()
            val params = decl.parameters.joinToString { it.getType().toString() }
            return "$name($params)"
        }
    }

    private val lineInfo: LineInfoMap = mutableMapOf()
    private val signatureInfo = mutableMapOf<String, String>()

    private val filePaths = mutableMapOf<PsiFile, Pair<String, Boolean>>()

    fun registerClass(clazz: ClassNode) {
        register(clazz, clazz.name)
    }

    fun registerMethod(clazz: ClassNode, method: MethodNode) {
        register(method, clazz.name + "#" + method.name + method.desc)
    }

    fun registerField(clazz: ClassNode, field: FieldNode) {
        register(field, clazz.name + "#" + field.name)
    }

    fun registerSignature(decl: JCTree.JCMethodDecl, method: MethodNode) {
        signatureInfo[getJavacSignature(decl)] = method.name + method.desc
    }

    private fun register(asmNode: Any, fqName: String) {
        val psiElement = kaptContext.origins[asmNode]?.element ?: return
        register(fqName, psiElement)
    }

    private fun register(fqName: String, psiElement: PsiElement) {
        val textRange = psiElement.textRange ?: return

        val (path, isRelative) = getFilePathRelativePreferred(psiElement.containingFile)
        lineInfo[fqName] = KotlinPosition(path, isRelative, textRange.startOffset)
    }

    private fun getFilePathRelativePreferred(file: PsiFile): Pair<String, Boolean> {
        return filePaths.getOrPut(file) {
            val absolutePath = file.virtualFile.canonicalPath ?: file.virtualFile.path
            val absoluteFile = File(absolutePath)
            val baseFile = file.project.basePath?.let { File(it) }

            if (absoluteFile.exists() && baseFile != null && baseFile.exists()) {
                val relativePath = absoluteFile.relativeToOrNull(baseFile)?.path
                if (relativePath != null) {
                    return@getOrPut Pair(relativePath, true)
                }
            }

            return@getOrPut Pair(absolutePath, false)
        }
    }

<<<<<<< HEAD   (f5d847 Kotlin SDK auto-creation is disabled now #KT-23059 Fixed)
    fun serialize(): ByteArray {
=======
    fun getClassMetadataCommentText(): String {
>>>>>>> BRANCH (709940 Add changelog for 1.2.21)
        val os = ByteArrayOutputStream()
        val oos = ObjectOutputStream(os)

        oos.writeInt(METADATA_VERSION)

        oos.writeInt(lineInfo.size)
        for ((fqName, kotlinPosition) in lineInfo) {
            oos.writeUTF(fqName)
            oos.writeUTF(kotlinPosition.path)
            oos.writeBoolean(kotlinPosition.isRelativePath)
            oos.writeInt(kotlinPosition.pos)
        }

        oos.writeInt(signatureInfo.size)
        for ((javacSignature, methodDesc) in signatureInfo) {
            oos.writeUTF(javacSignature)
            oos.writeUTF(methodDesc)
        }

<<<<<<< HEAD   (f5d847 Kotlin SDK auto-creation is disabled now #KT-23059 Fixed)
        oos.flush()
        return os.toByteArray()
    }

    class FileInfo(private val lineInfo: LineInfoMap, private val signatureInfo: Map<String, String>) {
        companion object {
            val EMPTY = FileInfo(mutableMapOf(), emptyMap())
=======
        oos.writeInt(signatureInfo.size)
        for ((javacSignature, methodDesc) in signatureInfo) {
            oos.writeUTF(javacSignature)
            oos.writeUTF(methodDesc)
>>>>>>> BRANCH (709940 Add changelog for 1.2.21)
        }

<<<<<<< HEAD   (f5d847 Kotlin SDK auto-creation is disabled now #KT-23059 Fixed)
=======
        oos.flush()
        return METADATA_COMMENT_PREFIX + Base64.getEncoder().encodeToString(os.toByteArray())
    }

    class FileInfo(private val lineInfo: LineInfoMap, private val signatureInfo: Map<String, String>) {
        companion object {
            val EMPTY = FileInfo(mutableMapOf(), emptyMap())

            fun parse(comment: String): FileInfo {
                val (lineInfo, signatureInfo) = deserializeMetadata(comment)
                return FileInfo(lineInfo, signatureInfo)
            }
        }

>>>>>>> BRANCH (709940 Add changelog for 1.2.21)
        fun getPositionFor(fqName: String) = lineInfo[fqName]
        fun getMethodDescriptor(decl: JCTree.JCMethodDecl) = signatureInfo[getJavacSignature(decl)]
    }
}