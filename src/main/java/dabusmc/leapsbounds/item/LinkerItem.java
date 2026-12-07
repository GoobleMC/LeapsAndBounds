package dabusmc.leapsbounds.item;

import net.minecraft.world.item.Item;

public class LinkerItem extends Item
{
    public LinkerItem()
    {
        Item.Properties properties = new Item.Properties();
        properties.stacksTo(1);
        super(properties);
    }
}
