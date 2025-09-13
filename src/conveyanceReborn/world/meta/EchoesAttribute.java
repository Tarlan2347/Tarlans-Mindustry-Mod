package conveyanceReborn.world.meta;

import mindustry.world.meta.Attribute;

public class EchoesAttribute {
    public static Attribute dust, umbrelith, bioactivity, verdantine;

    public static void load(){
        // Register a new attribute named "dust"
        dust = Attribute.add("dust");
        umbrelith = Attribute.add("umbrelith");
        bioactivity = Attribute.add("bioactivity");
        verdantine = Attribute.add("verdantine");
    }
}