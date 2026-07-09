public class Demo {

  public static void main(String[] args) {
    // Create the basic consultation with an initial cost
    MedicalService service = new BasicConsultation(100.00);

    // Add a blood test
    service = new BloodTest(service);

    // Add an X-Ray
    service = new XRay(service);

    // Add a medicine package
    service = new Medicine(service);

    // Display the final bill
    System.out.println("========== Hospital Bill ==========");
    System.out.println("Services: " + service.getDescription());
    System.out.println("Total Cost: $" + service.getCost());
  }
}
