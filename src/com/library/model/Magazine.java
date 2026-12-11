package com.library.model;

public class Magazine extends LibraryItem {
    private int issueNumber;
    public Magazine(int id, String title, int year, int issueNumber){
        super(id, title, year);
        setIssueNumber(issueNumber);
    }

    public int getIssueNumber(){
        return issueNumber;
    }
    public void setIssueNumber(int issueNumber){
        if (issueNumber <= 0) {
            throw new IllegalArgumentException("Issue number must be greater than 0.");
        }
        this.issueNumber = issueNumber;
    }
    @Override
    public String getDetails() {
        return "MAGAZINE\n"
                + "ID: " + getId() + "\n"
                + "Title: " + getTitle() + "\n"
                + "Year: " + getYear() + "\n"
                + "Issue No.: " + issueNumber + "\n"
                + "Status: For library use only";
    }
    @Override
    public String getType() {
        return "Magazine";
    }
    @Override
    public String toString() {
        return super.toString() + " - Issue " + issueNumber;
    }
}
