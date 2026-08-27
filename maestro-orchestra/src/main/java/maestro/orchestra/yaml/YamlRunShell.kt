package maestro.orchestra.yaml

import com.fasterxml.jackson.annotation.JsonCreator

data class YamlRunShell(
    val command: String,
    val output: String? = null,
    val env: Map<String, String> = emptyMap(),
    val timeout: Long? = null,
    val `when`: YamlCondition? = null,
    val label: String? = null,
    val optional: Boolean = false,
) {

    companion object {

        @JvmStatic
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        fun parse(command: String) = YamlRunShell(
            command = command,
        )
    }
}
