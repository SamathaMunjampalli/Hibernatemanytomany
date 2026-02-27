public class ProjectEntity {
private int projectid;
private String projectName;
public ProjectEntity() {
  super();
  // TODO Auto-generated constructor stub
}
public ProjectEntity(int projectid, String projectName) {
  super();
  this.projectid = projectid;
  this.projectName = projectName;
}
public int getProjectid() {
  return projectid;
}
public void setProjectid(int projectid) {
  this.projectid = projectid;
}
public String getProjectName() {
  return projectName;
}
public void setProjectName(String projectName) {
  this.projectName = projectName;
}
@Override
public int hashCode() {
  final int prime = 31;
  int result = 1;
  result = prime * result + ((projectName == null) ? 0 : projectName.hashCode());
  result = prime * result + projectid;
  return result;
}
@Override
public boolean equals(Object obj) {
  if (this == obj)
    return true;
  if (obj == null)
    return false;
  if (getClass() != obj.getClass())
    return false;
  ProjectEntity other = (ProjectEntity) obj;
  if (projectName == null) {
    if (other.projectName != null)
      return false;
  } else if (!projectName.equals(other.projectName))
    return false;
  if (projectid != other.projectid)
    return false;
  return true;
}
@Override
public String toString() {
  return "ProjectEntity [projectid=" + projectid + ", projectName=" + projectName + "]";
}



}