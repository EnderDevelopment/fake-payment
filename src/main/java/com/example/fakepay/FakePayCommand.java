package com.example.fakepay;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.arguments.DoubleArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandManager;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.minecraft.network.chat.Component;

import java.util.Locale;

public final class FakePayCommand {
    private FakePayCommand() {
    }

    public static void register() {
        ClientCommandRegistrationCallback.EVENT.register((dispatcher, registryAccess) ->
                dispatcher.register(ClientCommandManager.literal("payy")
                        .then(ClientCommandManager.argument("player", StringArgumentType.word())
                                .then(ClientCommandManager.argument("amount", DoubleArgumentType.doubleArg(0.01))
                                        .executes(ctx -> execute(ctx.getSource(),
                                                StringArgumentType.getString(ctx, "player"),
                                                DoubleArgumentType.getDouble(ctx, "amount")))))));
    }

    private static int execute(FabricClientCommandSource source, String player, double amount) {
        double tax = Math.round(amount * FakePayMod.TAX_RATE * 100.0) / 100.0;
        double received = Math.round((amount - tax) * 100.0) / 100.0;

        source.sendFeedback(Component.empty()
                .append(Component.literal("§8§m                                                    "))
                .append(Component.literal("\n§e✦ PAYMENT §7from §b" + player))
                .append(Component.literal("\n§7Amount: §a$" + format(amount)))
                .append(Component.literal("\n§7Tax (2%): §c-$" + format(tax)))
                .append(Component.literal("\n§7You receive: §a$" + format(received)))
                .append(Component.literal("\n§8§m                                                    ")));
        source.sendFeedback(FakePayMod.prefix("§fVisual only — §cno payment was actually sent."));
        return Command.SINGLE_SUCCESS;
    }

    private static String format(double value) {
        return String.format(Locale.US, "%,.2f", value);
    }
}
