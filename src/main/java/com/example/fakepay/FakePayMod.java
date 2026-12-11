package com.example.fakepay;

import net.fabricmc.api.ModInitializer;
import net.minecraft.network.chat.Component;

public final class FakePayMod implements ModInitializer {
    public static final String MOD_ID = "fakepay";
    public static final double TAX_RATE = 0.02;

    @Override
    public void onInitialize() {
        FakePayCommand.register();
    }

    public static Component prefix(String text) {
        return Component.literal("§8[§6FakePay§8] §7" + text);
    }
}
