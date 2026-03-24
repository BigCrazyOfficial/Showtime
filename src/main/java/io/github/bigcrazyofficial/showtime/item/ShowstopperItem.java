package io.github.bigcrazyofficial.showtime.item;

import io.github.bigcrazyofficial.showtime.entity.ShowtimeBallEntity;
import io.github.bigcrazyofficial.showtime.item.component.ComponentTypes;
import io.github.bigcrazyofficial.showtime.util.Sounds;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Item.Properties;
import net.minecraft.world.item.ItemStack;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionHand;
import net.minecraft.util.Mth;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

public class ShowstopperItem extends Item {
    public ShowstopperItem(Properties settings) {
        super(settings);
    }

    @Override
    public boolean allowComponentsUpdateAnimation(Player player, InteractionHand hand, ItemStack oldStack, ItemStack newStack) {
        return false;
    }

    @Override
    public boolean isBarVisible(ItemStack stack) {
        return stack.get(ComponentTypes.BALL_CHARGES) < 4;
    }

    public int getRechargeTimer(ItemStack stack){
        return stack.get(ComponentTypes.RECHARGE_TIMER);
    }

    public void setRechargeTimer(ItemStack stack, int i){
        stack.set(ComponentTypes.RECHARGE_TIMER, i);
    }
    @Override
    public int getBarColor(ItemStack stack) {
        return Mth.hsvToRgb(1.0f, 0.5f, 1.0f);
    }

    @Override
    public int getBarWidth(ItemStack stack) {
        float i = (float)stack.get(ComponentTypes.BALL_CHARGES);
        return Mth.clamp(Math.round(i * 13.0f / 4f), 0, 13);
    }

    @Override
    public void inventoryTick(ItemStack stack, ServerLevel world, Entity entity, @Nullable EquipmentSlot slot){
        int charges = stack.get(ComponentTypes.BALL_CHARGES);
        if(charges <= 3){
           this.setRechargeTimer(stack, this.getRechargeTimer(stack) - 1);
            if(this.getRechargeTimer(stack) <= 0){
                this.setRechargeTimer(stack, 20);
                stack.set(ComponentTypes.BALL_CHARGES, charges + 1);
                world.playSound(null, entity.blockPosition(), Sounds.STAFF_RECHARGE, SoundSource.PLAYERS, 1, 1);
            }
        }
    }
    @Override
    public InteractionResult use(Level world, Player user, InteractionHand hand) {
        ItemStack stack = user.getItemInHand(hand);
        int charges = stack.get(ComponentTypes.BALL_CHARGES);
        if (charges > 0) {
            if (world instanceof ServerLevel serverWorld) {
                ShowtimeBallEntity ball = new ShowtimeBallEntity(serverWorld, user, user.getX(), user.getEyeY(), user.getZ());
                ball.shootFromRotation(user, user.getXRot(), user.getYRot(), 0.0f, 1.05f, 0f);
                world.addFreshEntity(ball);
            }
            world.playSound(null, user.blockPosition(), Sounds.BALL_THROW, SoundSource.PLAYERS, 1, 1);
            if(!user.hasInfiniteMaterials()) {
                stack.set(ComponentTypes.BALL_CHARGES, charges - 1);
            }
            this.setRechargeTimer(stack, 30);
            user.awardStat(Stats.ITEM_USED.get(this));
            return InteractionResult.SUCCESS;
        }
        return InteractionResult.FAIL;
    }
}
