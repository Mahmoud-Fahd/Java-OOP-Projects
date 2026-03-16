package Exam;

public class Time {
    private int hours;
    private int minutes;
    private int seconds;
    
    public Time(){
        this(0,0,0);
    }
    
    public Time(int hours, int minutes, int seconds){
        if (hours >=0 && hours < 24){
            this.hours = hours;
        }
        else{
            this.hours = 0;
        }
        
        if (minutes >=0 && minutes < 60){
            this.minutes = minutes;
        }
        else{
            this.minutes = 0;
        }
        
        if (seconds >= 0 && seconds < 60){
            this.seconds = seconds;
        }
        else{
            this.seconds = 0;
        }
    }
    
    public int getHours(){
        return hours;
    }
    
    public void setHours(int hours){
        this.hours = hours;
    }
    
    public int getMinutes(){
        return minutes;
    }
    
    public void setMinutes(int minutes){
        this.minutes = minutes;
    }
    
    public int getSeconds(){
        return seconds;
    }
    
    public void setSeconds(int seconds){
        this.seconds = seconds;
    }
    
    public void tick(){
        seconds++;
        if (seconds == 60){
            seconds = 0;
            incrementMinutes();
        }
    }
    
    public void incrementMinutes(){
        minutes++;
        if (minutes == 60){
            minutes = 0;
            incrementHours();
        }
    }
    
    public void incrementHours(){
        hours++;
        if (hours == 12){
            hours = 0;
            
        }
    }
    
    public void printTime(){
//        System.out.println("Time: "+hours+" : "+minutes+" : "+seconds);
        System.out.println(String.format("%02d:%02d:%02d",hours,minutes,seconds));
    }
}
