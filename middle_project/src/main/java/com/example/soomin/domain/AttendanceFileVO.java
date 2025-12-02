package com.example.soomin.domain;

import lombok.Data;

@Data
public class AttendanceFileVO {
	private Integer attendFileId;
	private Integer attendId;
	private String attendFileSavepath;
	private String attendFileMD5;
	private String attendFileReason;
	private String attendFileOrigin;
}
