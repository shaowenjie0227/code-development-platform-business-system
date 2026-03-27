export interface ApiResult<T> {
  code: number
  message: string
  data: T
}

export interface LoginForm {
  username: string
  password: string
}

export interface LoginUser {
  adminId: number
  username: string
  realName: string
  loginTime?: number
}

export interface LoginResponse {
  token: string
  tokenType: string
  expireSeconds: number
  adminId: number
  username: string
  realName: string
}

export interface MenuItem {
  id: number
  parentId: number
  menuName: string
  menuType: number
  routePath?: string
  componentPath?: string
  permissionCode?: string
  icon?: string
  sortNo: number
  visible: number
  status: number
}

export interface LowCodeApp {
  id: number
  appCode: string
  appName: string
  packageBase: string
  moduleName: string
  tablePrefix?: string
  author?: string
  status: number
  remark?: string
}

export interface LowCodeAppForm {
  appCode: string
  appName: string
  packageBase: string
  moduleName: string
  tablePrefix?: string
  author?: string
  remark?: string
}

export interface LowCodeField {
  id?: number
  tableId?: number
  columnName: string
  columnComment: string
  dbType: string
  javaType: string
  tsType: string
  columnLength?: number | null
  columnScale?: number | null
  isPk: number
  isRequired: number
  isUnique: number
  isInsert: number
  isEdit: number
  isList: number
  isQuery: number
  queryType?: string
  htmlType: string
  dictType?: string
  sortNo: number
}

export interface LowCodeTable {
  id: number
  appId: number
  appName?: string
  tableName: string
  tableComment: string
  className: string
  businessName: string
  functionName: string
  genMode: number
  tplCategory: string
  hasAudit: number
  status: number
  remark?: string
  fields?: LowCodeField[]
}

export interface LowCodeTableForm {
  appId?: number
  tableName: string
  tableComment: string
  className: string
  businessName: string
  functionName: string
  genMode: number
  tplCategory: string
  hasAudit: number
  remark?: string
  fields: LowCodeField[]
}

export interface GeneratedFile {
  fileName: string
  filePath: string
  content: string
}

export interface GeneratorPreview {
  tableId: number
  tableName: string
  className: string
  createTableSql: string
  backendFiles: GeneratedFile[]
  frontendFiles: GeneratedFile[]
}

export interface PublishRecord {
  id: number
  tableId: number
  publishVersion: string
  artifactType: string
  targetSystem: string
  publishStatus: number
  artifactPath: string
  createTime: string
}

export interface ExportResult {
  tableId: number
  tableName: string
  sqlFile: string
  backendFiles: string[]
  frontendFiles: string[]
}
