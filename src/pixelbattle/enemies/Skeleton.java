package pixelbattle.enemies;

import pixelbattle.core.Enemy;
import pixelbattle.core.Skill;
import pixelbattle.core.Target;
import pixelbattle.engine.Sprite;

public class Skeleton extends Enemy {
    private boolean revived;

    public Skeleton() {
        super("Скелет", 50, new Sprite("skelet_idle_anim", 4, 6));

        addSkill(new Skill("Кістяний удар", Target.ENEMY, 0, (user, target) -> {
            int damage = target.takeDamage(random(8, 12));
            return user.getName() + " б'є " + target.getName() + ": " + damage + " шкоди";
        }));
    }

    @Override
    protected int modifyIncomingDamage(int damage) {
        if (!revived && damage >= getHp()) {
            revived = true;
            return getHp() - 1;
        }
        return damage;
    }
}
