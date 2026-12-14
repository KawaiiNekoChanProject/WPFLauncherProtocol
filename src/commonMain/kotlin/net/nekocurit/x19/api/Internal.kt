package net.nekocurit.x19.api

import io.ktor.client.statement.bodyAsBytes
import net.nekocurit.mc.MCEncryptUtils
import net.nekocurit.mc.response.ResponseBase.Companion.throwOnNotOk
import net.nekocurit.utils.json
import net.nekocurit.x19.X19UserAPI
import net.nekocurit.x19.data.ResponseX19Base
import net.nekocurit.x19.data.internal.X19InternalModuleSwitchStatus

suspend fun X19UserAPI.getInternalModuleSwitchStatus() = postWithAuth(
    path = "/new-module-switch",
    body = """{"key":"value"}""",
    hasEncrypt = true
)
    .let { MCEncryptUtils.httpDecrypt(it.bodyAsBytes()) }
    .let { json.decodeFromString<ResponseX19Base>(it) }
    .throwOnNotOk()
    .decode<X19InternalModuleSwitchStatus>(this)