package pl.romanski.headpilot.domain.model

data class ServerConfig (
    val host: String,
    val port: Int = 443,
    val useHttps: Boolean = true
)