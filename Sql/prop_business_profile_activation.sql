create table if not exists prop_business_profile_activation(
activation_id bigint not null,
onboarding_id bigint null,
profile_status varchar(255) null,
activation_channel varchar(255) null,
activated_by varchar(255) null,
activated_string varchar(255) null,
deactivated_by varchar(255) null,
deactivated_string varchar(255) null,
status_remarks varchar(255) null,
current_status varchar(255) null,
constraint prop_business_profile_activation_pk primary key(activation_id));