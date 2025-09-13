package conveyanceReborn.content;

import arc.graphics.*;
import arc.graphics.g2d.*;
import arc.math.*;
import mindustry.entities.Effect;
import static arc.graphics.g2d.Draw.*;
import static mindustry.graphics.Drawf.*;
import static arc.math.Angles.randLenVectors;


public class EchoesFx {
    public static Effect nyctumCreeping;

    public static void load(){
        nyctumCreeping = new Effect(40f, e -> {
            color(Color.valueOf("0a0010"), Color.black, e.fout() / 5f + Mathf.randomSeedRange(e.id, 0.12f));

            randLenVectors(e.id, 2, 1f + e.fin() * 3f, (x, y) -> {
                Fill.circle(e.x + x, e.y + y, 0.2f + e.fout() * 1.2f);
            });
        });
    }
}
