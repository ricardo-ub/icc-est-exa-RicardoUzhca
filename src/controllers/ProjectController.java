package controllers;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

import models.SoftwareProject;

public class ProjectController {

  public Set<SoftwareProject> filterAndOrderProjects(List<SoftwareProject> projects, double minimumWorkload){
    Set<SoftwareProject> resultado = new TreeSet<>((c1,c2) -> {
      int comp = Double.compare(c2.getMetrics().getWorkload(), c1.getMetrics().getWorkload());
      if(comp!=0) return comp;

      return c1.getProjectCode().compareToIgnoreCase(c2.getProjectCode());
    });

    for (SoftwareProject project : projects) {
        if(project.getMetrics().getWorkload() >= minimumWorkload){
          resultado.add(project);
        }
      }

    return resultado;
  }

  public List <SoftwareProject> classifyAndExtractProjects(List<SoftwareProject> projects, String requestedCategory){
    Map<String, Set<SoftwareProject>> resultado = new TreeMap<>();
    resultado.put("CRITICAL", new TreeSet<>((c1,c2)->{
      int comp = Integer.compare(c2.getPriority(), c1.getPriority());

      if (comp!=0) return comp;
      return c1.getProjectCode().compareToIgnoreCase(c2.getProjectCode());
    }));

    
    resultado.put("STANDARD", new TreeSet<>((c1,c2)->{
      int comp = Integer.compare(c2.getPriority(), c1.getPriority());

      if (comp!=0) return comp;
      return c1.getProjectCode().compareToIgnoreCase(c2.getProjectCode());
    }));

    resultado.put("SMALL", new TreeSet<>((c1,c2)->{
      int comp = Integer.compare(c2.getPriority(), c1.getPriority());

      if (comp!=0) return comp;
      return c1.getProjectCode().compareToIgnoreCase(c2.getProjectCode());
    }));

    for (SoftwareProject project : projects) {
      double carga = project.getPriority();
      int pendingTasks = project.getPriority();
      String categoria;

      if (carga>= 900 || pendingTasks>=18) {
        categoria="CRITICAL";
      }else if (carga>= 350) {
        categoria="STANDARD";
      }else{
        categoria="SMALL";
      }
    }

    return resultado;
  }
}
