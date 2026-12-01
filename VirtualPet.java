public class VirtualPet{
	private String name;
	private int hunger, happiness;
	
	public VirtualPet(String name){
		this.name = name;
		hunger = 5;
		happiness = 5;
	}
	
	public VirtualPet(String name, int hunger, int happiness){
		this.name = name;
		this.hunger = hunger;
		this.happiness = happiness;
	}
	
	public String getName(){
		return name;
	}
	
	public int getHunger(){
		return this.hunger;
	}
	public int getHappiness(){
		return happiness;
	}
		public void feed() {
		hunger = hunger -3;
		if ( hunger <= 0){
			hunger = 0;
	}
}
	public void play() {
		happiness = happiness +2;
		hunger = hunger +1;
		if ( hunger >= 10) {
			hunger = 10;
		}
		if ( happiness >= 10 ) {
			happiness = 10;
		}
	}
	public boolean isHappy() {
		return happiness >= 7 && hunger <= 4;
		}
		
	public String toString() {
		return name + " (hunger " + hunger + ", happiness " + happiness  +")"; 
}
}

		
		
