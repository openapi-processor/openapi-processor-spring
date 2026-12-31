/*
 * Copyright 2023 https://github.com/openapi-processor/openapi-processor-spring
 * PDX-License-Identifier: Apache-2.0
 */

package io.openapiprocessor.spring.writer.java

import io.openapiprocessor.spring.processor.SpringApiOptions
import java.io.Writer

class PackageInfoWriter(val options: SpringApiOptions) {

    fun writePackageInfo(target: Writer) {
        when(options.springNullable) {
            "jspecify" -> {
                target.write("""
                    @org.jspecify.annotations.NullMarked
                    package ${options.packageName}.spring;
                    """.trimIndent())
            }
            "springframework", null -> {
                target.write("""
                    @org.springframework.lang.NonNullApi
                    @org.springframework.lang.NonNullFields
                    package ${options.packageName}.spring;
                    """.trimIndent())
            }
        }
    }
}
