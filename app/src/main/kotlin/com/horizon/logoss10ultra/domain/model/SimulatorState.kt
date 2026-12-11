package com.horizon.logoss10ultra.domain.model

enum class OperatingMode { Manual, Adaptive }
enum class RgbPreset { Ice, Violet, Amber, Emerald, Crimson }
enum class LightingEffect { Steady, Pulse, Spectrum }

data class SimulatorState(
    val mode: OperatingMode = OperatingMode.Manual,
    val peltierOn: Boolean = false,
    val pumpOn: Boolean = false,
    val pumpSpeed: Int = 40,
    val fanOn: Boolean = false,
    val fanSpeed: Int = 50,
    val outputPercent: Int = 0,
    val adaptiveTargetC: Double = 30.0,
    val rgbOn: Boolean = true,
    val rgbPreset: RgbPreset = RgbPreset.Ice,
    val brightnessPercent: Int = 70,
    val lightingEffect: LightingEffect = LightingEffect.Steady
) {
    init {
        require(outputPercent in 0..100 && outputPercent % 10 == 0)
        require(pumpSpeed in 0..100 && pumpSpeed % 10 == 0)
        require(fanSpeed in 0..100 && fanSpeed % 10 == 0)
        require(brightnessPercent in 0..100 && brightnessPercent % 10 == 0)
        require(adaptiveTargetC.isFinite() && adaptiveTargetC in 20.0..40.0)
        require(peltierOn || outputPercent == 0)
        require(!peltierOn || (pumpOn && fanOn))
    }

    val simulatedTemperatureC: Double
        get() = (31.2 - (if (peltierOn) outputPercent * 0.045 else 0.0) +
            (if (pumpOn) 0.0 else 0.8) + (if (fanOn) 0.0 else 0.6)).coerceIn(5.0, 40.0)

    val simulatedPowerW: Double
        get() = (if (peltierOn) outputPercent * 0.32 else 0.0) +
            (if (pumpOn) pumpSpeed * 0.028 else 0.0) +
            (if (fanOn) fanSpeed * 0.016 else 0.0)

    val adaptiveDemoOutput: Int
        get() = quantizePercentage(((31.0 - adaptiveTargetC) * 10.0).toInt())

    val rgbLabel: String
        get() = if (rgbOn) "${rgbPreset.name} · ${brightnessPercent}%" else "OFF"
}

fun quantizePercentage(value: Int): Int = ((value.coerceIn(0, 100) + 5) / 10 * 10).coerceIn(0, 100)
