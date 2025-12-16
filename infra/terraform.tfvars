aws_region = "ap-south-1"

cluster_name = "order-platform-eks"

vpc_cidr_block = "10.0.0.0/16"

public_subnets = [
  "10.0.1.0/24",
  "10.0.2.0/24"
]

private_subnets = [
  "10.0.3.0/24",
  "10.0.4.0/24"
]
db_password = "password1234!"

github_org  = "sanjeevkpune"              # your GitHub username/org
github_repo = "order-platform"       # your repo name