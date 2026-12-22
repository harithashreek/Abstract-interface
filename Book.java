class Employee{
int ID;
String name;
int Salary;
Employee(int i,String n,int s){
ID=i;
name=n;
Salary=s;
System.out.println(ID);
System.out.println(name);
System.out.println(Salary);
}
}
class Book{
public static void main(String[] args){
Employee e = new Employee(12364,"HARITHA SHREE",100000);
}
}
