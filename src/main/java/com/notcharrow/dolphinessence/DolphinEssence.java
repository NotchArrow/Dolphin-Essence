package com.notcharrow.dolphinessence;

import net.fabricmc.api.ModInitializer;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.server.level.ServerPlayer;

public class DolphinEssence implements ModInitializer {
	@Override
	public void onInitialize() {
		ServerTickEvents.END_SERVER_TICK.register(server -> {
			for (ServerPlayer player : server.getPlayerList().getPlayers()) {
				if (player.hasEffect(MobEffects.CONDUIT_POWER)) {
					player.addEffect(
							new MobEffectInstance(MobEffects.DOLPHINS_GRACE, 5, 0,
									true, true, true));
				}
			}
		});
	}
}