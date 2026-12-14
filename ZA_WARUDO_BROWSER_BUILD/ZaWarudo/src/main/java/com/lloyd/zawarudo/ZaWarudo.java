package com.lloyd.zawarudo;

import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Mod(ZaWarudo.MOD_ID)
public class ZaWarudo {
    public static final String MOD_ID = "zawarudo";
    // Server-side duration. The caster is deliberately excluded from the freeze.
    static final Map<UUID, Long> ACTIVE_STOPS = new ConcurrentHashMap<>();
    static final Map<UUID, UUID> FROZEN_BY = new ConcurrentHashMap<>();

    public ZaWarudo() {
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
        bus.addListener(this::commonSetup);
        MinecraftForge.EVENT_BUS.register(this);
        MinecraftForge.EVENT_BUS.register(TimeStopEvents.class);
    }

    private void commonSetup(FMLCommonSetupEvent event) { }

    public static void activate(ServerPlayer caster) {
        long now = caster.serverLevel().getGameTime();
        ACTIVE_STOPS.put(caster.getUUID(), now + 600L); // 30 seconds at 20 TPS
        caster.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 640, 3, false, true, true)); // Strength IV
        caster.addEffect(new MobEffectInstance(MobEffects.DIG_SPEED, 640, 2, false, true, true)); // Haste III
        caster.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 640, 254, false, true, true)); // Resistance 255
        caster.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 640, 2, false, true, true)); // Speed III
        caster.addEffect(new MobEffectInstance(MobEffects.JUMP, 640, 2, false, true, true)); // Jump Boost III
    }

    public static boolean isStopActive(ServerPlayer caster) {
        Long end = ACTIVE_STOPS.get(caster.getUUID());
        return end != null && caster.serverLevel().getGameTime() < end;
    }

    public static class TimeStopEvents {
        @SubscribeEvent
        public static void onLivingTick(LivingEvent.LivingTickEvent event) {
            LivingEntity entity = event.getEntity();
            if (entity.level().isClientSide || entity instanceof ServerPlayer) return;
            for (Map.Entry<UUID, Long> stop : ACTIVE_STOPS.entrySet()) {
                if (entity.level() instanceof net.minecraft.server.level.ServerLevel level) {
                    if (level.getGameTime() < stop.getValue()) {
                        // Freeze living entities in the same dimension; this prototype does not yet
                        // intercept block ticks, projectiles, block entities, or other players.
                        event.setCanceled(true);
                        return;
                    }
                }
            }
            ACTIVE_STOPS.entrySet().removeIf(e -> !(entity.level() instanceof net.minecraft.server.level.ServerLevel l) || l.getGameTime() >= e.getValue());
        }
    }
}
