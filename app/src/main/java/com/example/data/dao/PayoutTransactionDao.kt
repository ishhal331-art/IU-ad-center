package com.example.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.data.model.PayoutTransaction
import kotlinx.coroutines.flow.Flow

@Dao
interface PayoutTransactionDao {
    @Query("SELECT * FROM payout_transactions ORDER BY timestamp DESC")
    fun getAllPayouts(): Flow<List<PayoutTransaction>>

    @Query("SELECT * FROM payout_transactions WHERE status = 'PENDING_APPROVAL' ORDER BY timestamp DESC")
    fun getPendingPayouts(): Flow<List<PayoutTransaction>>

    @Query("SELECT SUM(amountPkr) FROM payout_transactions WHERE status = 'APPROVED_DISBURSED'")
    fun getTotalApprovedPaidOutPkr(): Flow<Double?>

    @Query("SELECT SUM(amountPkr) FROM payout_transactions WHERE status = 'PENDING_APPROVAL'")
    fun getTotalPendingApprovalAmountPkr(): Flow<Double?>

    @Query("SELECT * FROM payout_transactions WHERE id = :payoutId LIMIT 1")
    suspend fun getPayoutById(payoutId: Long): PayoutTransaction?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPayout(payout: PayoutTransaction): Long

    @Update
    suspend fun updatePayout(payout: PayoutTransaction)

    @Query("UPDATE payout_transactions SET status = 'APPROVED_DISBURSED', approvedTimestamp = :timestamp, adminReviewerNotes = 'Approved & Disbursed by Owner' WHERE id = :payoutId")
    suspend fun approvePayout(payoutId: Long, timestamp: Long)

    @Query("UPDATE payout_transactions SET status = 'REJECTED', rejectionReason = :reason, adminReviewerNotes = :reason WHERE id = :payoutId")
    suspend fun rejectPayout(payoutId: Long, reason: String)

    @Query("DELETE FROM payout_transactions")
    suspend fun clearAll()
}
