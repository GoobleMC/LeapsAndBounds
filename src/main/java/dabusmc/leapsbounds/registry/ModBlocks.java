package dabusmc.leapsbounds.registry;

import dabusmc.leapsbounds.Reference;
import dabusmc.leapsbounds.block.CreativePowerBankBlock;
import dabusmc.leapsbounds.block.EnergizingRodBlock;
import dabusmc.leapsbounds.block.GatewayBlock;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Function;

public class ModBlocks
{

    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(Reference.MOD_ID);

    public static final DeferredBlock<Block> GATEWAY = registerBlock("gateway",
            properties -> new GatewayBlock(properties
                    .strength(4f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.IRON)));

    public static final DeferredBlock<Block> ENERGIZING_ROD = registerBlock("energizing_rod",
            properties -> new EnergizingRodBlock(properties
                    .strength(4f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.IRON)));

    public static final DeferredBlock<Block> CREATIVE_POWER_BANK = registerBlock("creative_power_bank",
            properties -> new CreativePowerBankBlock(properties
                    .strength(4f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.IRON)));


    public static void register(IEventBus bus)
    {
        BLOCKS.register(bus);
    }

    private static <T extends Block> DeferredBlock<T> registerBlock(String name, Function<BlockBehaviour.Properties, T> function)
    {
        DeferredBlock<T> result = BLOCKS.registerBlock(name, function);
        registerBlockItem(name, result);
        return result;
    }

    private static <T extends Block> void registerBlockItem(String name, DeferredBlock<T> block)
    {
        ModItems.ITEMS.registerItem(name, (properties -> new BlockItem(block.get(), properties.useBlockDescriptionPrefix())));
    }

}
