create database if not exists bugtrail;
use bugtrail;

create table users(
username varchar(100),
fullname varchar(100) not null,
mail_id varchar(150)  not null unique,
password varchar(255) not null,
role enum ('ADMIN','MANAGER','DEVELOPER','TESTER') not null default 'TESTER',
primary key (username)
);

create table projects(
project_id int auto_increment,
project_name varchar(150) not null unique, 
project_desc varchar(300) not null,
primary key (project_id)
);

create table users_projects(
username varchar(100)not null,
project_id int not null,
primary key(username, project_id),
foreign key(username) references users(username) on update cascade,
foreign key(project_id) references projects(project_id) on update cascade
);

create table bugs(
bug_id int auto_increment,
project_id int not null,
title varchar(150) not null,
bug_desc varchar(1000) not null,
priority enum('LOW','MEDIUM','HIGH','CRITICAL') not null default 'LOW',
created_date datetime not null default current_timestamp, 
reporter varchar(100)not null,
primary key(bug_id),
foreign key(reporter) references users(username) on update cascade,
foreign key(project_id) references projects(project_id) on update cascade
);

create table bug_status_history(
serial_no int auto_increment,
bug_id int not null,
status enum('OPEN','IN_PROGRESS','RESOLVED', 'CLOSED') not null default 'OPEN',
assigned_to varchar(100),
changed_by varchar(100) not null,
changed_at datetime not null default current_timestamp,
primary key (serial_no),
foreign key(bug_id) references bugs(bug_id) on update cascade,
foreign key(assigned_to) references users(username) on update cascade,
foreign key(changed_by) references users(username) on update cascade
) /*T![auto_id_cache] AUTO_ID_CACHE 1 */;


Create table comments (
    comment_id   INT AUTO_INCREMENT,
    bug_id       INT NOT NULL,
    username     VARCHAR(100) NOT NULL,
    comment_text VARCHAR(500) NOT NULL,
    commented_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (comment_id),
    FOREIGN KEY (bug_id) REFERENCES bugs(bug_id) ON UPDATE CASCADE,
    FOREIGN KEY (username) REFERENCES users(username) ON UPDATE CASCADE
);
