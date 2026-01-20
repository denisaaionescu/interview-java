package com.inginerie.software.common;

import com.inginerie.software.common.student.StudentProfileDto;
import com.inginerie.software.common.user.UserProfileDto;

public class ProfileDto {
    private final UserProfileDto userProfile;
    private final StudentProfileDto studentProfile;
    private final boolean isStudent;

    public ProfileDto(UserProfileDto userProfile, StudentProfileDto studentProfile, boolean isStudent) {
        this.userProfile = userProfile;
        this.studentProfile = studentProfile;
        this.isStudent = isStudent;
    }

    public UserProfileDto getUserProfile() {
        return userProfile;
    }

    public StudentProfileDto getStudentProfile() {
        return studentProfile;
    }

    public boolean getIsStudent() {
        return isStudent;
    }
}
