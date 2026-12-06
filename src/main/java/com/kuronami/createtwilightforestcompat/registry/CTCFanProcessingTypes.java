package com.kuronami.createtwilightforestcompat.registry;

import com.kuronami.createtwilightforestcompat.CreateTwilightForestCompat;
import com.kuronami.createtwilightforestcompat.fan.DryingFanProcessingType;
import com.simibubi.create.api.registry.CreateRegistries;
import com.simibubi.create.content.kinetics.fan.processing.FanProcessingType;

import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class CTCFanProcessingTypes {

    public static final DeferredRegister<FanProcessingType> FAN_PROCESSING_TYPES =
            DeferredRegister.create(CreateRegistries.FAN_PROCESSING_TYPE, CreateTwilightForestCompat.MODID);

    public static final DeferredHolder<FanProcessingType, DryingFanProcessingType> DRYING =
            FAN_PROCESSING_TYPES.register("drying", DryingFanProcessingType::new);

    private CTCFanProcessingTypes() {
    }
}
