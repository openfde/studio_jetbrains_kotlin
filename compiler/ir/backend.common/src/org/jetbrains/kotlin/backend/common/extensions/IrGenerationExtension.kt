/*
 * Copyright 2010-2018 JetBrains s.r.o. and Kotlin Programming Language contributors.
 * Use of this source code is governed by the Apache 2.0 license that can be found in the license/LICENSE.txt file.
 */

package org.jetbrains.kotlin.backend.common.extensions

<<<<<<< HEAD   (eb3a53 Revert "Remove deprecated method from CommandLineProcessor")
import org.jetbrains.kotlin.backend.common.BackendContext
import org.jetbrains.kotlin.backend.common.ir.BuiltinSymbolsBase
import org.jetbrains.kotlin.config.LanguageVersionSettings
import org.jetbrains.kotlin.descriptors.ModuleDescriptor
=======
>>>>>>> BRANCH (d54243 [Gradle, JS] Output file of public package json as var for c)
import org.jetbrains.kotlin.extensions.ProjectExtensionDescriptor
import org.jetbrains.kotlin.ir.declarations.IrModuleFragment
<<<<<<< HEAD   (eb3a53 Revert "Remove deprecated method from CommandLineProcessor")
import org.jetbrains.kotlin.ir.descriptors.IrBuiltIns
import org.jetbrains.kotlin.ir.util.IrProvider
import org.jetbrains.kotlin.ir.util.SymbolTable
import org.jetbrains.kotlin.ir.util.TypeTranslator
import org.jetbrains.kotlin.resolve.BindingContext
=======
import org.jetbrains.kotlin.ir.linkage.IrDeserializer
>>>>>>> BRANCH (d54243 [Gradle, JS] Output file of public package json as var for c)

<<<<<<< HEAD   (eb3a53 Revert "Remove deprecated method from CommandLineProcessor")
class IrPluginContext(
    val moduleDescriptor: ModuleDescriptor,
    val bindingContext: BindingContext,
    val languageVersionSettings: LanguageVersionSettings,
    val symbolTable: SymbolTable,
    val typeTranslator: TypeTranslator,
    override val irBuiltIns: IrBuiltIns,
    val symbols: BuiltinSymbolsBase = BuiltinSymbolsBase(irBuiltIns.builtIns, symbolTable),
    val irProviders: List<IrProvider>
) : IrGeneratorContext()

interface IrGenerationExtension {
=======
interface IrGenerationExtension : IrDeserializer.IrLinkerExtension {
>>>>>>> BRANCH (d54243 [Gradle, JS] Output file of public package json as var for c)
    companion object :
        ProjectExtensionDescriptor<IrGenerationExtension>(
            "org.jetbrains.kotlin.irGenerationExtension", IrGenerationExtension::class.java
        )

<<<<<<< HEAD   (eb3a53 Revert "Remove deprecated method from CommandLineProcessor")
    fun generate(
        moduleFragment: IrModuleFragment,
        pluginContext: IrPluginContext
    )
=======
    fun generate(moduleFragment: IrModuleFragment, pluginContext: IrPluginContext)
>>>>>>> BRANCH (d54243 [Gradle, JS] Output file of public package json as var for c)
}
