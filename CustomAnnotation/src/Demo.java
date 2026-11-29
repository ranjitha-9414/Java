
public class Demo {

	int age;
	
	@minAge(age = 18)
	@maxAge( age = 100)
	
	void display(@oneParameter(parameter = 1) int age ) {
		System.out.println(age );
	}
}
