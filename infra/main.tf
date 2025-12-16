module "vpc" {
  source = "./modules/vpc"

  vpc_cidr_block  = var.vpc_cidr_block
  public_subnets  = var.public_subnets
  private_subnets = var.private_subnets
}

module "eks" {
  source = "./modules/eks"

  cluster_name = var.cluster_name
  vpc_id       = module.vpc.vpc_id
  subnet_ids   = module.vpc.private_subnet_ids
}
module "ecr" {
  source = "./modules/ecr"
}

module "rds" {
  source    = "./modules/rds"
  vpc_id    = module.vpc.vpc_id
  subnet_ids = module.vpc.private_subnet_ids

  db_name     = "order_platform"
  db_username = "app_user"
  db_password = var.db_password
}

module "s3_cloudfront" {
  source       = "./modules/s3_cloudfront"
  project_name = "order-platform"
}

module "github_oidc_role" {
  source      = "./modules/github_oidc_role"
  github_org  = "sanjeev"              # your GitHub username/org
  github_repo = "order-platform"       # your repo name
  role_name   = "github-oidc-role"
}

