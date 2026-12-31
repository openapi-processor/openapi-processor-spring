/*
 * Copyright 2026 https://github.com/openapi-processor/openapi-processor-spring
 * PDX-License-Identifier: Apache-2.0
 */

package io.openapiprocessor.spring.processor

import io.openapiprocessor.core.converter.ApiOptions

class SpringApiOptions: ApiOptions() {
    var springAnnotations: String = "mapping"
    var springVersion: String? = null
    var springNullable: String? = null
}
