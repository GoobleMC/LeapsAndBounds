package dabusmc.leapsbounds.registry;

import dabusmc.leapsbounds.Reference;
import dabusmc.leapsbounds.block.entity.CreativePowerBankBlockEntity;
import dabusmc.leapsbounds.block.entity.EnergizingRodBlockEntity;
import dabusmc.leapsbounds.block.entity.GatewayBlockEntity;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModBlockEntities
{

    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES = DeferredRegister.create(BuiltInRegistries.BLOCK_ENTITY_TYPE, Reference.MOD_ID);

    public static final Supplier<BlockEntityType<GatewayBlockEntity>> GATEWAY_BE = BLOCK_ENTITIES.register("gateway_be",
            () -> new BlockEntityType<>(GatewayBlockEntity::new, ModBlocks.GATEWAY.get()));

    public static final Supplier<BlockEntityType<EnergizingRodBlockEntity>> ENERGIZING_ROD_BE = BLOCK_ENTITIES.register("energizing_rod_be",
            () -> new BlockEntityType<>(EnergizingRodBlockEntity::new, ModBlocks.ENERGIZING_ROD.get()));

    public static final Supplier<BlockEntityType<CreativePowerBankBlockEntity>> CREATIVE_POWER_BANK_BE = BLOCK_ENTITIES.register("creative_power_bank_be",
            () -> new BlockEntityType<>(CreativePowerBankBlockEntity::new, ModBlocks.CREATIVE_POWER_BANK.get()));

    public static void register(IEventBus bus)
    {
        BLOCK_ENTITIES.register(bus);
    }

}
