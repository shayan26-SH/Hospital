public class BasicConsultation implements MedicalService {

  private double basicconsultation_cost;

  /**
   * @return the basicconsultation_cost
   */
  public double getBasicconsultation_cost() {
    return basicconsultation_cost;
  }

  /**
   * @param basicconsultation_cost the basicconsultation_cost to set
   */
  public void setBasicconsultation_cost(double basicconsultation_cost) {
    this.basicconsultation_cost = basicconsultation_cost;
  }

  /**
   * @param basicconsultation_cost
   */
  public BasicConsultation(double basicconsultation_cost) {
    this.basicconsultation_cost = basicconsultation_cost;
  }

  @Override
  public String getDescription() {
    // TODO Auto-generated method stub
    return "Basic Doctor Consultation";
  }

  @Override
  public double getCost() {
    // TODO Auto-generated method stub
    return getBasicconsultation_cost();
  }
}
