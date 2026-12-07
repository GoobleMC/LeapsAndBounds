package dabusmc.leapsbounds.registry;

import dabusmc.leapsbounds.Reference;
import dabusmc.leapsbounds.item.LinkerItem;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems
{

    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(Reference.MOD_ID);

    public static final DeferredItem<Item> LINKER = ITEMS.registerItem("linker_tool",
            properties -> new LinkerItem(properties
                    .stacksTo(1)));

    public static void register(IEventBus bus)
    {
        ITEMS.register(bus);
    }

}
