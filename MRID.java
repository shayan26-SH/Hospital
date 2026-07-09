public class MRID extends Service {

  /**
   * @param medicalService
   */
  public MRID(MedicalService medicalService) {
    super(medicalService);
  }

  @Override
  public String getDescription() {
    // TODO Auto-generated method stub
    return super.getDescription();
  }

  @Override
  public double getCost() {
    // TODO Auto-generated method stub
    return super.getCost() + 300.00;
  }
}
