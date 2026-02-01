public class Company {

    public int companyId;
    public String companyName;
    public double minCgpa;
    public int minArrears;
    public String requiredSkills;

    // Constructor WITH ID (used when fetching from DB)
    public Company(int companyId, String companyName,
                   double minCgpa, int minArrears, String requiredSkills) {

        this.companyId = companyId;
        this.companyName = companyName;
        this.minCgpa = minCgpa;
        this.minArrears = minArrears;
        this.requiredSkills = requiredSkills;
    }

    // Constructor WITHOUT ID (used when adding company)
    public Company(String companyName,
                   double minCgpa, int minArrears, String requiredSkills) {

        this.companyName = companyName;
        this.minCgpa = minCgpa;
        this.minArrears = minArrears;
        this.requiredSkills = requiredSkills;
    }
}
