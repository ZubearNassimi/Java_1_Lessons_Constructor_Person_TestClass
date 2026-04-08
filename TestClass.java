package Lessons.Constructor.Person;

public class TestClass
{
	public static void main(String[] args)
	{
		Name name = new Name("Satyendra", "Singh", "Narayan");
		//System.out.println(name);

		Address address = new Address("1249 Forestwood Drive", "Mississauga", "Ontario", "L5B 1B2");
		//System.out.println(address );

		Person person = new Person(name,address,"99154234234");
		System.out.println(person );

		Name name1 = new Name("Satyendra","Singh","Narayan");
		Address address1 = new Address("1249 Forestwood Drive", "Mississauga", "Ontario", "L5B 1B2");
		Person person1 = new Person(name,address,"99154234234");

		System.out.println(person == person1);
		System.out.println(person.equals(person1));
	}
}
