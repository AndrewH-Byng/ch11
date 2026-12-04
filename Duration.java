public class Duration{
	private int hours;
	private int minutes;
	private int seconds;
	private int remainingS1;
	
	
	
	public Duration(int hours, int minutes, int seconds){
		this.seconds = seconds%60;
		this.minutes = minutes%60 + seconds/60;
		this.hours = hours + minutes/60;
	}
	
	public Duration(int totalSeconds){
		this.hours = totalSeconds/3600;
		this.remainingS1 = totalSeconds%3600;
		this.minutes = remainingS1/60;
		this.seconds = remainingS1%60;
	}
	
	public int getHours(){
		return hours;
	}
	
	public int getMinutes(){
		return minutes;
	}
	public int getSeconds(){
		return seconds;
	}
	
		
	
	public int getTotalSeconds(){
		return hours*3600 + minutes*60 + seconds;
	}
	
	public Duration add(Duration other) {
		int m = this.minutes + other.minutes;
		int s = this.seconds + other.seconds;
		int h = this.hours + other.hours;
		Duration n = new Duration(h,m,s);
		return n;
	}
	
	private void normalize(){
		this.seconds = seconds%60;
		this.minutes = minutes%60 + seconds/60;
		this.hours = hours + minutes/60;
	}
	
	public void increment(int secs){
		this.seconds += secs;
		this.hours = hours + minutes/60;
		this.minutes = minutes%60 + seconds/60;
		this.seconds = seconds%60;
		
}
	public boolean equals(Duration other){
		if (this.getTotalSeconds() == other.getTotalSeconds()){
		return true;
	}
	return false;
}
	public String toString(){
		return String.format("%02d", hours) + ":" + String.format("%02d", minutes) + ":" + String.format("%02d", seconds);
		
}
}
	
	
		
		
		
