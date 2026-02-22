public class ActionItem {
    private String task;
    private String owner;
    private String dueDate;

    public ActionItem(String task, String owner, String dueDate) {
        this.task = task;
        this.owner = owner;
        this.dueDate = dueDate;
    }

    public String getTask() { return task; }
    public String getOwner() { return owner; }
    public String getDueDate() { return dueDate; }

    @Override
    public String toString() {
        return String.format("| %-20s | %-15s | %-12s |", task, owner, dueDate);
    }

    public String toSerialised() {
        return task + "|" + owner + "|" + dueDate;
    }

    public static ActionItem fromSerialised(String s) {
        String[] parts = s.split("\\|", -1);
        if (parts.length >= 3) return new ActionItem(parts[0], parts[1], parts[2]);
        return null;
    }
}
