public class ExamPreparation extends PlanItem {

    public ExamPreparation(String title, int daysUntil, int estimatedHours) {
        super(title, daysUntil, estimatedHours);
    }

    @Override
    public boolean isUrgent() {
        return daysUntil <= 5 && !completed;
    }

    @Override
    public String getType() {
        return "ExamPreparation";
    }
}