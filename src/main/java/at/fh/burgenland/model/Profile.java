package at.fh.burgenland.model;

public class Profile {
  boolean isAdult;
  String name;

  String gender;

  public Profile(boolean isAdult, String name, String gender) {
    this.isAdult = isAdult;
    this.name = name;
    this.gender = gender;
  }

  @Override
  public String toString() {
    return "Profile{" +
        "isAdult=" + isAdult +
        ", name='" + name + '\'' +
        ", gender='" + gender + '\'' +
        '}';
  }

  public String getGender() {
    return gender;
  }

  public void setGender(String gender) {
    this.gender = gender;
  }

  public boolean isAdult() {
    return isAdult;
  }

  public void setAdult(boolean adult) {
    isAdult = adult;
  }

  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

}
