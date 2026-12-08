public class Hero{
	private int Hp, power, maxHp;
	private static int HeroCount;
	private String name;
	
	public Hero (String name, int maxHp, int power){
		Hp = maxHp;
		this.maxHp = maxHp;
		HeroCount ++;
		this.name = name;
		this.power = power;
	}
	
	public String getName(){
		return name;
	}
	
	public int getPower(){
		return power;
	}
	
	public int getHp(){
		return Hp;
	}
	
	public static int getHeroCount(){
		return HeroCount;
	}
	
	public boolean isDefeated(){
		if (Hp <= 0){
			return true;
	}
	return false;
}
	public void takeDamage(int amount){
		if (Hp - amount >= 0){
		Hp = Hp - amount;
	} else if (Hp - amount < 0){
		Hp = 0;
	}
}
	
	public void heal(int amount){
	if (Hp < 0){
		if (Hp + amount < maxHp){
		Hp += amount;
	}else if (Hp + amount > maxHp){
		Hp = maxHp;
	}
}
}
	
	public boolean attack(Hero target){
		if (this.getName().equals(target.getName())||this.isDefeated()){
			return false;
		} else {
			target.takeDamage(this.power);
			return true; 
		}
	}
	
	public String toString(){
		if (Hp <= 0){
		return name + " [DEFEATED]";
	}else{
		return name + " [HP" + Hp + "/" + maxHp + "]" ;
	}
}
}
	
			
		
		
		
