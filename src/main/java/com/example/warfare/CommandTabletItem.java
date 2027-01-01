package com.example.warfare;

import net.minecraft.core.Holder;
import com.example.warfare.Orders.Order;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;

import java.util.ArrayList;
import java.util.List;
import java.util.StringJoiner;

public class CommandTabletItem extends Item {

    private static final double RADIUS = 16.0;

    public CommandTabletItem(Properties properties) {
        super(properties);
    }

    private static List<LivingEntity> squad(Level level, Player commander) {
        List<LivingEntity> targets = new ArrayList<>();
        for (Player p : level.players()) {
            if (p != commander && p.distanceToSqr(commander) <= RADIUS * RADIUS) {
                targets.add(p);
            }
        }
        return targets;
    }

    static void applyOrder(Order o, LivingEntity target, Level level, Player commander) {
        switch (o.id) {
            case "assault" -> {
                target.addEffect(new MobEffectInstance(MobEffects.SPEED, o.durationTicks, o.amplifier));
                target.addEffect(new MobEffectInstance(MobEffects.STRENGTH, o.durationTicks, o.amplifier));
            }
            case "trench" -> {
                target.addEffect(new MobEffectInstance(MobEffects.HASTE, o.durationTicks, o.amplifier));
            }
            case "defense" -> {
                target.addEffect(new MobEffectInstance(MobEffects.RESISTANCE, o.durationTicks, o.amplifier));
                target.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, o.durationTicks, o.amplifier));
            }
            case "recon" -> {
                target.addEffect(new MobEffectInstance(MobEffects.NIGHT_VISION, o.durationTicks, o.amplifier));
                target.addEffect(new MobEffectInstance(MobEffects.GLOWING, o.durationTicks, o.amplifier));
            }
            case "retreat" -> {
                target.addEffect(new MobEffectInstance(MobEffects.SPEED, o.durationTicks, o.amplifier));
                target.addEffect(new MobEffectInstance(MobEffects.REGENERATION, o.durationTicks, o.amplifier));
            }
            default -> {
            }
        }
        if (target instanceof ServerPlayer sp) {
            sp.sendSystemMessage(Component.literal("[ORDER] " + o.name + " - " + commander.getName().getString()));
        }
        level.playSound(null, target.blockPosition(),
                SoundEvents.EXPERIENCE_ORB_PICKUP, SoundSource.PLAYERS, 0.8F, 1.4F);
    }

    private static InteractionResult issue(Order o, Player player, ItemStack stack) {
        Level level = player.level();
        if (!level.isClientSide()) {
            List<LivingEntity> targets = squad(level, player);
            StringJoiner names = new StringJoiner(", ");
            for (LivingEntity t : targets) {
                applyOrder(o, t, level, player);
                names.add(t.getName().getString());
            }
            player.sendSystemMessage(Component.literal(
                    "[TABLET] Order issued: " + o.name + " (" + targets.size() + " soldier(s): " + names + ")"));
            player.getCooldowns().addCooldown(stack, 100);
            if (level instanceof ServerLevel sl) {
                sl.playSound(null, player.blockPosition(),
                        SoundEvents.NOTE_BLOCK_BELL.value(), SoundSource.PLAYERS, 1.0F, 1.2F);
            }
            return InteractionResult.SUCCESS_SERVER;
        }
        return InteractionResult.SUCCESS;
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        Order order = Orders.RECON;
        return issue(order, player, stack(player, hand));
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        return issue(Orders.ASSAULT, context.getPlayer(), context.getItemInHand());
    }

    private static ItemStack stack(Player player, InteractionHand hand) {
        ItemStack s = player.getItemInHand(hand);
        return s.getItem() instanceof CommandTabletItem ? s : player.getItemInHand(InteractionHand.MAIN_HAND);
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, TooltipDisplay display,
                                java.util.function.Consumer<Component> tooltip, TooltipFlag flag) {
        tooltip.accept(Component.literal("Right-click: Recon order"));
        tooltip.accept(Component.literal("Use on block: Assault order"));
        tooltip.accept(Component.literal("Commands: /warfare <order> [player]"));
    }
}
