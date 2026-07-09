public class Medicine extends Service {

  public Medicine(MedicalService medicalService) {
    super(medicalService);
    // TODO Auto-generated constructor stub
  }

  @Override
  public String getDescription() {
    // TODO Auto-generated method stub
    return super.getDescription();
  }

  @Override
  public double getCost() {
    // TODO Auto-generated method stub
    return super.getCost() + 40.00;
  }
}
