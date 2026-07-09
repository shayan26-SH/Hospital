public class XRay extends Service {

  public XRay(MedicalService medicalService) {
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
    return super.getCost() + 80.00;
  }
}
