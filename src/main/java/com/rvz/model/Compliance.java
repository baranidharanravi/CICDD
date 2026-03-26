package com.rvz.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Compliance {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int complianceId;
	private String complianceDescription;
	private String severity;
	public int getComplianceId() {
		return complianceId;
	}
	public void setComplianceId(int complianceId) {
		this.complianceId = complianceId;
	}
	public String getComplianceDescription() {
		return complianceDescription;
	}
	public void setComplianceDescription(String complianceDescription) {
		this.complianceDescription = complianceDescription;
	}
	public String getSeverity() {
		return severity;
	}
	public void setSeverity(String severity) {
		this.severity = severity;
	}
	
}
