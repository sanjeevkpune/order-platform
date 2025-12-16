variable "aws_region" {
  type        = string
  description = "AWS region to deploy resources"
}

variable "cluster_name" {
  type        = string
  description = "EKS cluster name"
}

variable "vpc_cidr_block" {
  type        = string
  description = "CIDR block for VPC"
}

variable "public_subnets" {
  type        = list(string)
  description = "Public subnet CIDRs"
}

variable "private_subnets" {
  type        = list(string)
  description = "Private subnet CIDRs"
}
variable "db_password" {
  type      = string
  sensitive = true
}
variable "github_org" {
  type = string
  description = "github_org"
}

variable "github_repo" {
  type = string
  description = "github_repo"
}