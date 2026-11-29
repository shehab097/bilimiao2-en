package bilibili.api.ticket.v1

import bilibili.grpc.GRPCMethod

object TicketGRPC {
@JvmStatic
fun getTicket(
    req: bilibili.api.ticket.v1.GetTicketRequest,
) = GRPCMethod<
    bilibili.api.ticket.v1.GetTicketRequest, 
    bilibili.api.ticket.v1.GetTicketResponse
>(
    "bilibili.api.ticket.v1.Ticket/GetTicket",
    req,
    bilibili.api.ticket.v1.GetTicketResponse.Companion
)

@JvmStatic
fun genWebTicket(
    req: bilibili.api.ticket.v1.GenWebTicketRequest,
) = GRPCMethod<
    bilibili.api.ticket.v1.GenWebTicketRequest, 
    bilibili.api.ticket.v1.GenWebTicketResponse
>(
    "bilibili.api.ticket.v1.Ticket/GenWebTicket",
    req,
    bilibili.api.ticket.v1.GenWebTicketResponse.Companion
)
}