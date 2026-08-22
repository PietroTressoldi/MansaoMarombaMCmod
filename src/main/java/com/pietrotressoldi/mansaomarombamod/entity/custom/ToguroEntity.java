package com.pietrotressoldi.mansaomarombamod.entity.custom;

import com.pietrotressoldi.mansaomarombamod.Item.ModItems;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.ai.goal.LookAroundGoal;
import net.minecraft.entity.ai.goal.LookAtEntityGoal;
import net.minecraft.entity.ai.goal.WanderAroundFarGoal;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.passive.MerchantEntity;
import net.minecraft.entity.passive.PassiveEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.village.TradeOffer;
import net.minecraft.village.TradeOfferList;
import net.minecraft.village.TradedItem;
import net.minecraft.world.ServerWorldAccess;
import net.minecraft.world.World;
import net.minecraft.world.poi.PointOfInterestStorage;
import net.minecraft.world.poi.PointOfInterestTypes;
import org.jetbrains.annotations.Nullable;

//TODO: Efeitos sonoros e arrumar o spawn
public class ToguroEntity extends MerchantEntity {

    public ToguroEntity(EntityType<? extends MerchantEntity> entityType, World world) {
        super(entityType, world);
    }

    public static DefaultAttributeContainer.Builder createToguroAttributes() {
        return MobEntity.createLivingAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 20.0)
                .add(EntityAttributes.GENERIC_MOVEMENT_SPEED, 0.35)
                .add(EntityAttributes.GENERIC_ATTACK_DAMAGE, 2)
                .add(EntityAttributes.GENERIC_FOLLOW_RANGE, 16.0);

    }

    @Override
    public ActionResult interactMob(PlayerEntity player, Hand hand) {

        if (!this.getWorld().isClient) {
            if (this.getOffers().isEmpty()) {
                return ActionResult.CONSUME;
            }
            if (this.getCustomer() == null) {
                this.setCustomer(player);
                this.sendOffers(player, this.getDisplayName(), 1);
            }
        }
        return ActionResult.SUCCESS;
    }


    public static boolean canSpawn(EntityType<ToguroEntity> type, ServerWorldAccess world,
                                   SpawnReason reason, BlockPos pos, Random random) {
        ServerWorld serverWorld = world.toServerWorld(); // converte ServerWorldAccess -> ServerWorld

        return world.getBlockState(pos.down()).isSideSolidFullSquare(world, pos.down(), Direction.UP)
                && serverWorld.getPointOfInterestStorage()
                .getInCircle(
                        entry -> entry.getKey()
                                .map(key -> key.equals(PointOfInterestTypes.MEETING))
                                .orElse(false),
                        pos, 48,
                        PointOfInterestStorage.OccupationStatus.ANY
                )
                .findAny()
                .isPresent();
    }

    @Override
    protected void initGoals() {
        this.goalSelector.add(0, new LookAroundGoal(this));
        this.goalSelector.add(1, new WanderAroundFarGoal(this, 0.6));
        this.goalSelector.add(2, new LookAtEntityGoal(this, PlayerEntity.class, 8.0f));
    }

    @Override
    protected void afterUsing(TradeOffer offer) {

    }

    @Override
    protected void fillRecipes() {
        TradeOfferList offers = this.getOffers();

        offers.add(new TradeOffer(
                new TradedItem(Items.EMERALD, 5),
                new ItemStack(ModItems.WHISKY_SABOR_ENERGETICO, 1),
                10,
                5,
                0.05f
        ));

        offers.add(new TradeOffer(
                new TradedItem(Items.EMERALD, 10),
                new ItemStack(ModItems.WHISKY_SABOR_TIGRINHO, 1),
                10,
                10,
                0.05f
        ));

        offers.add(new TradeOffer(
                new TradedItem(Items.EMERALD, 15),
                new ItemStack(ModItems.WHISKY_SABOR_JOB, 1),
                10,
                15,
                0.05f
        ));

        offers.add(new TradeOffer(
                new TradedItem(ModItems.WHISKY_SABOR_JOB, 1),
                new ItemStack(Items.EMERALD, 13),
                10,
                15,
                0.05f
        ));

        offers.add(new TradeOffer(
                new TradedItem(ModItems.WHISKY_SABOR_TIGRINHO, 1),
                new ItemStack(Items.EMERALD, 8),
                10,
                10,
                0.05f
        ));

        offers.add(new TradeOffer(
                new TradedItem(ModItems.WHISKY_SABOR_ENERGETICO, 1),
                new ItemStack(Items.EMERALD, 4),
                10,
                5,
                0.05f
        ));
    }

    @Override
    public @Nullable PassiveEntity createChild(ServerWorld world, PassiveEntity entity) {
        return null;
    }

    @Override
    public boolean canImmediatelyDespawn(double distanceSquared) {
        return false; // não some sozinho
    }

}
