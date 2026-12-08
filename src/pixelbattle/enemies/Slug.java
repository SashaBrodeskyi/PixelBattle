package pixelbattle.enemies;

import pixelbattle.core.Enemy;
import pixelbattle.core.Fighter;
import pixelbattle.core.Skill;
import pixelbattle.core.Target;
import pixelbattle.core.Ultimate;
import pixelbattle.engine.Sprite;

public class Slug extends Enemy {
    public Slug() {
        super("Слимак", 40, new Sprite("slug_anim", 4, 6));

        addSkill(new Skill("Висмоктування", Target.ENEMY, 0, (user, target) -> {
            int damage = target.takeDamage(random(4, 7));
            int healed = user.heal(damage);
            return user.getName() + " висмоктує сили з " + target.getName()
                    + ": " + damage + " шкоди, +" + healed + " HP";
        }));

        setUltimate(new Ultimate() {
            @Override
            public String getName() {
                return "Міцний кокон";
            }

            @Override
            public String getDescription() {
                return "Відновлює 15 HP та зменшує шкоду вдвічі до наступного ходу";
            }

            @Override
            public String activate(Fighter user, Fighter[] allies, Fighter[] enemies) {
                int healed = user.heal(15);
                user.setGuarding(true);
                return user.getName() + " ховається в кокон: +" + healed + " HP та захист";
            }
        });
    }
}
