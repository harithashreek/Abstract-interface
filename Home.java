interface RemoteControl{
void turnOn();
void turnOff();
}
class Television implements RemoteControl{
public void turnOn(){
System.out.println("The Television is ON");
}
public void turnOff(){
System.out.println("The Television is OFF");
}
}
class Home{
public static void main(String[] args){
Television t = new Television();
t.turnOn();
t.turnOff();
}
}
