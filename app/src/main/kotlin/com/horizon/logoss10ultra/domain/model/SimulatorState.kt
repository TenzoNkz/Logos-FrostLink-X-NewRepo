package com.horizon.logoss10ultra.domain.model

data class SimulatorState(
    val peltierOn: Boolean = false,
    val pumpOn: Boolean = false,
    val fanOn: Boolean = false,
    val outputPercent: Int = 0,
    val rgbOn: Boolean = true,
    val brightnessPercent: Int = 60,
    val colorHex: String = "#70E0F5"
) {
    init {
        require(outputPercent in 0..100 && outputPercent % 10 == 0)
        require(brightnessPercent in 0..100)
        require(colorHex.matches(Regex("#[0-9A-Fa-f]{6}")))
        require(peltierOn || outputPercent == 0)
        require(!peltierOn || (pumpOn && fanOn))
    }
}
