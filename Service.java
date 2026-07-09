public abstract class Service implements MedicalService {

  protected MedicalService medicalService;

  /**
   * @param medicalService
   */
  public Service(MedicalService medicalService) {
    this.medicalService = medicalService;
  }

  @Override
  public String getDescription() {
    return medicalService.getDescription();
  }

  @Override
  public double getCost() {
    return medicalService.getCost();
  }
}
