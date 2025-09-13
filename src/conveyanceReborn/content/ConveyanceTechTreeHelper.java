package conveyanceReborn.content;

import mindustry.content.TechTree.TechNode;
import mindustry.ctype.UnlockableContent;
import mindustry.type.ItemStack;

public class ConveyanceTechTreeHelper {
    public static TechNode autoCostNode(TechNode parent, UnlockableContent content, ItemStack[] researchCosts){
        if(researchCosts != null){
            // Explicit override
            return new TechNode(parent, content, researchCosts);
        } else if(content.researchRequirements() != null && content.researchRequirements().length > 0){
            // Use the content’s own requirements
            return new TechNode(parent, content, content.researchRequirements());
        } else {
            // Fallback: free/unlocked node
            return new TechNode(parent, content, ItemStack.empty);
        }
    }
}
