package javaTutorial;

public class Switch_Statement_String {

	public static void main(String[] args) {

		String tiempo = "lloviendo";

		switch (tiempo){
			case "nublado":
				System.out.println("me abrigrare un poco");
				break;
			case "caluroso":
				System.out.println("usare sandalias y saldre con una botella de agua");
				break;
			case "lloviendo":
				System.out.println("me abrigare bastante y saldre con paraguas");
				break;
			default:
				System.out.println("el tiempo es agradable");
				break;
				}
		}
	}
